package irvine.oeis.a257;

import irvine.oeis.CoprimeSpiral;

/**
 * A257337 Construct spiral of numbers on square grid as in Comments; sequence gives terms along the "4" arm.
 * @author Gregory Morse
 */
public class A257337 extends CoprimeSpiral {

  /** Construct the sequence. */
  public A257337() {
    super(false, Distinct.GLOBAL, 2);
  }
}
