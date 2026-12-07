package irvine.oeis.a354;

import irvine.oeis.FilterSequence;
import irvine.oeis.a090.A090252;

/**
 * A354149 Odd numbers in A090252 in order of appearance.
 * @author Gregory Morse
 */
public class A354149 extends FilterSequence {

  /** Construct the sequence. */
  public A354149() {
    super(1, new A090252(), ODD);
  }
}
