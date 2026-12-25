package irvine.oeis.a127;

import java.util.ArrayDeque;
import java.util.Deque;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a014.A014486;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A127301 Matula-Goebel signatures for plane general trees encoded by A014486.
 * @author Gregory Morse
 */
public class A127301 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A127301() {
    super(0, new A014486(), A127301::signature);
  }

  /**
   * Encode the tree given by its depth-first Dyck word.
   * @param word binary Dyck word
   * @return Matula number
   */
  protected static Z signature(final Z word) {
    final Deque<Z> stack = new ArrayDeque<>();
    stack.push(Z.ONE);
    for (int i = word.bitLength() - 1; i >= 0; --i) {
      if (word.testBit(i)) {
        stack.push(Z.ONE);
      } else {
        final Z branch = Functions.PRIME.z(stack.pop());
        stack.push(stack.pop().multiply(branch));
      }
    }
    return stack.pop();
  }
}
