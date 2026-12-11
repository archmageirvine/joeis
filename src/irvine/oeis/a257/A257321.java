package irvine.oeis.a257;

import irvine.oeis.CoprimeSpiral;

/**
 * A257321 Construct spiral of numbers on square grid as in Comments; sequence gives terms along the "2" arm.
 * @author Gregory Morse
 */
public class A257321 extends CoprimeSpiral {

  /** Construct the sequence. */
  public A257321() {
    super(true, Distinct.NONE, 0);
  }
}
