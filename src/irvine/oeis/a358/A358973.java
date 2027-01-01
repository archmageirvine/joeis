package irvine.oeis.a358;

import irvine.oeis.a001.A001221;
import irvine.oeis.a337.A337455;

/**
 * A358973 Numbers of the form m + omega(m) with m a positive integer.
 * @author Gregory Morse
 */
public class A358973 extends A337455 {

  /** Construct the sequence. */
  public A358973() {
    super(new A001221());
  }
}
