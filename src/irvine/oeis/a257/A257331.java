package irvine.oeis.a257;

import irvine.oeis.CoprimeSpiral;

/**
 * A257331 Construct spiral of numbers on square grid as in Comments; sequence gives terms along the "5" arm.
 * @author Gregory Morse
 */
public class A257331 extends CoprimeSpiral {

  /** Construct the sequence. */
  public A257331() {
    super(true, Distinct.GLOBAL, 2);
  }
}
