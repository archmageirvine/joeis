package irvine.oeis.a257;

import irvine.oeis.CoprimeSpiral;

/**
 * A257328 Construct spiral of numbers on square grid as in Comments; sequence gives terms along the "7" arm.
 * @author Gregory Morse
 */
public class A257328 extends CoprimeSpiral {

  /** Construct the sequence. */
  public A257328() {
    super(true, Distinct.ARM, 3);
  }
}
