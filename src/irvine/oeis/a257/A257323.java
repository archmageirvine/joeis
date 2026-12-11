package irvine.oeis.a257;

import irvine.oeis.CoprimeSpiral;

/**
 * A257323 Construct spiral of numbers on square grid as in Comments; sequence gives terms along the "5" arm.
 * @author Gregory Morse
 */
public class A257323 extends CoprimeSpiral {

  /** Construct the sequence. */
  public A257323() {
    super(true, Distinct.NONE, 2);
  }
}
