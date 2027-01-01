package irvine.oeis.a329;

import irvine.math.z.Z;

/**
 * A329311 a(n) is the product of the numbers k such that a(n-2*k) = a(n-k) and 0 &lt; n-2*k &lt; n-k &lt; n.
 * @author Gregory Morse
 */
public class A329311 extends A329257 {

  /** Construct the sequence. */
  public A329311() {
    super(1, Z::multiply);
  }
}
