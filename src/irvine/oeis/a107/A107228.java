package irvine.oeis.a107;

import irvine.math.z.Zeckendorf;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A107228 Numbers having no even terms in their Zeckendorf representation.
 * @author Gregory Morse
 */
public class A107228 extends FilterSequence {

  /** Construct the sequence. */
  public A107228() {
    super(1, new A000027(), n -> Zeckendorf.indices(Zeckendorf.encode(n)).noneMatch(k -> k % 3 == 0));
  }
}
