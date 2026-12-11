package irvine.oeis.a257;

import irvine.oeis.CoprimeSpiral;

/**
 * A257332 Construct spiral of numbers on square grid as in Comments; sequence gives terms along the "7" arm.
 * @author Gregory Morse
 */
public class A257332 extends CoprimeSpiral {

  /** Construct the sequence. */
  public A257332() {
    super(true, Distinct.GLOBAL, 3);
  }
}
