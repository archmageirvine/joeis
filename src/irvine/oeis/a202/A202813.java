package irvine.oeis.a202;

import irvine.oeis.a001.A001113;
import irvine.oeis.a090.A090897;

/**
 * A202813 Next n digits of e.
 * @author Gregory Morse
 */
public class A202813 extends A090897 {

  /** Construct the sequence. */
  public A202813() {
    super(new A001113());
  }
}
