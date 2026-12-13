package irvine.oeis.a382;

import irvine.math.z.Z;
import irvine.oeis.CompositionPartSequence;
import irvine.oeis.CompositionParts;

/**
 * A382288 Number of records in the n-th composition in standard order.
 * @author Gregory Morse
 */
public class A382288 extends CompositionPartSequence {

  /** Construct the sequence. */
  public A382288() {
    super(0, 0, p -> Z.valueOf(CompositionParts.records(p)));
  }
}
