package irvine.oeis.a154;

import irvine.math.z.Z;
import irvine.oeis.PermutationInverseSequence;

/**
 * A154448 Permutation of nonnegative integers induced by wreath recursion a=s(b,c), b=s(c,a), c=(c,c), starting from state a, rewriting bits from the second most significant bit toward the least significant end.
 * @author Gregory Morse
 */
public class A154448 extends PermutationInverseSequence {

  /** Construct the sequence. */
  public A154448() {
    super(0, new A154447(), Z.ZERO);
  }
}
