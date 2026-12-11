package irvine.oeis.a257;

import irvine.oeis.CoprimeSpiral;

/**
 * A257327 Construct spiral of numbers on square grid as in Comments; sequence gives terms along the "5" arm.
 * @author Gregory Morse
 */
public class A257327 extends CoprimeSpiral {

  /** Construct the sequence. */
  public A257327() {
    super(true, Distinct.ARM, 2);
  }
}
