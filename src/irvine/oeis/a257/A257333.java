package irvine.oeis.a257;

import irvine.oeis.CoprimeSpiral;

/**
 * A257333 Construct spiral of numbers on square grid as in Comments; sequence gives terms along the "2" arm.
 * @author Gregory Morse
 */
public class A257333 extends CoprimeSpiral {

  /** Construct the sequence. */
  public A257333() {
    super(false, Distinct.ARM, 0);
  }
}
