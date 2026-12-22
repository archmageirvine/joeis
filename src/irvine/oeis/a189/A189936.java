package irvine.oeis.a189;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a076.A076763;

/**
 * A189936 Odd numbers in A076763.
 * @author Gregory Morse
 */
public class A189936 extends FilterSequence {

  /** Construct the sequence. */
  public A189936() {
    super(1, new A076763(), Z::isOdd);
  }
}
