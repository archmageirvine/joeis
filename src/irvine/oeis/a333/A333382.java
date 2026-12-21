package irvine.oeis.a333;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.CompositionPartSequence;
import irvine.oeis.CompositionParts;

/**
 * A333382 Number of adjacent unequal parts in the n-th composition in standard-order.
 * @author Gregory Morse
 */
public class A333382 extends CompositionPartSequence {

  /** Construct the sequence. */
  public A333382() {
    super(0, 0, p -> Z.valueOf(Arrays.stream(CompositionParts.differences(p, false)).filter(d -> d != 0).count()));
  }
}
