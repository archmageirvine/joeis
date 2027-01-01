package irvine.oeis.a361;

import irvine.oeis.PrependSequence;
import irvine.oeis.a066.A066884;
import irvine.oeis.triangle.RowSumSequence;

/**
 * A361074 Sum of the j-th number with binary weight n-j+1 over all j in [n].
 * @author Gregory Morse
 */
public class A361074 extends PrependSequence {

  /** Construct the sequence. */
  public A361074() {
    super(0, new RowSumSequence(1, new A066884()), 0);
  }
}
