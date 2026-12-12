package irvine.oeis.a257;

import irvine.oeis.CoprimeSpiral;

/**
 * A257335 Construct spiral of numbers on square grid as in Comments; sequence gives terms along the "2" arm.
 * @author Gregory Morse
 */
public class A257335 extends CoprimeSpiral {

  /** Construct the sequence. */
  public A257335() {
    super(false, Distinct.GLOBAL, 0);
  }
}
