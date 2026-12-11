package irvine.oeis.a257;

import irvine.oeis.CoprimeSpiral;

/**
 * A257322 Construct spiral of numbers on square grid as in Comments; sequence gives terms along the "3" arm.
 * @author Gregory Morse
 */
public class A257322 extends CoprimeSpiral {

  /** Construct the sequence. */
  public A257322() {
    super(true, Distinct.NONE, 1);
  }
}
