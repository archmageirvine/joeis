package irvine.oeis.a257;

import irvine.oeis.CoprimeSpiral;

/**
 * A257324 Construct spiral of numbers on square grid as in Comments; sequence gives terms along the "7" arm.
 * @author Gregory Morse
 */
public class A257324 extends CoprimeSpiral {

  /** Construct the sequence. */
  public A257324() {
    super(true, Distinct.NONE, 3);
  }
}
