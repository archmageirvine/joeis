package irvine.oeis.a303;

import irvine.oeis.a000.A000027;
import irvine.oeis.transform.UnitGroupLabels;

/**
 * A303755 Ordinal transform of A289625.
 * @author Gregory Morse
 */
public class A303755 extends UnitGroupLabels {

  /** Construct the sequence. */
  public A303755() {
    super(1, new A000027(), true);
  }
}
