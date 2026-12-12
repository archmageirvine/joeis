package irvine.oeis.a333;

import irvine.math.z.Z;
import irvine.oeis.CompositionPartSequence;
import irvine.oeis.CompositionParts;

/**
 * A333224
 * @author Gregory Morse
 */
public class A333224 extends CompositionPartSequence {

  /** Construct the sequence. */
  public A333224() {
    super(0, 0, p -> Z.valueOf(CompositionParts.intervalSums(p).cardinality()));
  }
}
