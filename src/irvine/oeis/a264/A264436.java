package irvine.oeis.a264;

import irvine.oeis.triangle.Inverse;

/**
 * A264436 Triangle read by rows, inverse Bell transform of the complementary Bell numbers (A000587); T(n,k) for n&gt;=0 and 0&lt;=k&lt;=n.
 * @author Gregory Morse
 */
public class A264436 extends Inverse {

  /** Construct the sequence. */
  public A264436() {
    super(0, new A264435());
  }
}
