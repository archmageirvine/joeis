package irvine.oeis.a257;

import irvine.oeis.CoprimeSpiral;

/**
 * A257329 Construct spiral of numbers on square grid as in Comments; sequence gives terms along the "2" arm.
 * @author Gregory Morse
 */
public class A257329 extends CoprimeSpiral {

  /** Construct the sequence. */
  public A257329() {
    super(true, Distinct.GLOBAL, 0);
  }
}
