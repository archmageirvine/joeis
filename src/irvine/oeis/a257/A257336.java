package irvine.oeis.a257;

import irvine.oeis.CoprimeSpiral;

/**
 * A257336 Construct spiral of numbers on square grid as in Comments; sequence gives terms along the "3" arm.
 * @author Gregory Morse
 */
public class A257336 extends CoprimeSpiral {

  /** Construct the sequence. */
  public A257336() {
    super(false, Distinct.GLOBAL, 1);
  }
}
