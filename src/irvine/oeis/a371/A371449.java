package irvine.oeis.a371;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;
import irvine.oeis.closure.MultiplicativeClosureSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A371449 Numbers whose prime indices are not powers of 2.
 * @author Gregory Morse
 */
public class A371449 extends MultiplicativeClosureSequence {

  /** Construct the sequence. */
  public A371449() {
    super(1, new SimpleTransformSequence(new FilterSequence(1, new A000027(), n -> n.bitCount() != 1), Functions.PRIME::z));
  }
}
