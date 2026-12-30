package irvine.oeis.a213;

import irvine.math.z.Z;
import irvine.oeis.recur.MexSequence;

/**
 * A213912 a(1) = 1; for n&gt;1, a(n) = floor(sqrt(a(n-1))) if that number is not already in the sequence, otherwise a(n) = 3*a(n-1).
 * @author Gregory Morse
 */
public class A213912 extends MexSequence {

  /** Construct the sequence. */
  public A213912() {
    super(1, (s, n) -> {
      final Z root = s.previous().sqrt();
      return s.contains(root) ? s.previous().multiply(3) : root;
    }, "1");
  }
}
