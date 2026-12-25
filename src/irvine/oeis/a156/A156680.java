package irvine.oeis.a156;

import irvine.oeis.a020.A020884;
import irvine.oeis.transform.PairTransformSequence;

/**
 * A156680 Consider primitive Pythagorean triangles (A^2 + B^2 = C^2, gcd (A, B) = 1, A &lt; B&lt;C); sequence gives values of B-A, sorted to correspond to increasing A (A020884(n)).
 * @author Gregory Morse
 */
public class A156680 extends PairTransformSequence {

  /** Construct the sequence. */
  public A156680() {
    super(1, new A156678(), new A020884(), (n, u, v) -> u.subtract(v));
  }
}
