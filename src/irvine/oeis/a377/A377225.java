package irvine.oeis.a377;

import irvine.math.z.Z;
import irvine.oeis.AbsoluteGreedySequence;

/**
 * A377225 a(0) = 0, a(1) = 1, a(2) = -1, a(3) = 2, and for n &gt; 3, a(n) is the least integer (in absolute value) not yet in the sequence sharing a factor with a(n-1); in case of a tie, preference is given to the positive value.
 * @author Gregory Morse
 */
public class A377225 extends AbsoluteGreedySequence {

  /** Construct the sequence. */
  public A377225() {
    super(0, (u, v) -> u.gcd(v).compareTo(Z.ONE) > 0, 0, 1, -1, 2);
  }
}
