package irvine.oeis.a184;

import irvine.oeis.cons.RapidProductExpansion;

/**
 * A184084 Decimal expansion of Product_{p=primes} (1-1/(2^p+1)).
 * @author Gregory Morse
 */
public class A184084 extends RapidProductExpansion {

  /** Construct the sequence. */
  public A184084() {
    super(0, new A184083().getCR().inverse());
  }
}
