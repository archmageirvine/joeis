package irvine.oeis.a124;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.CompositionPartSequence;
import irvine.oeis.CompositionParts;

/**
 * A124764 Number of non-falls (levels or rises) for compositions in standard order.
 * @author Gregory Morse
 */
public class A124764 extends CompositionPartSequence {

  /** Construct the sequence. */
  public A124764() {
    super(0, 0, p -> Z.valueOf(Arrays.stream(CompositionParts.differences(p, false)).filter(d -> d >= 0).count()));
  }
}
