package irvine.oeis.a099;

import irvine.oeis.PartialProductSequence;
import irvine.oeis.a000.A000129;
import irvine.oeis.memory.MemorySequence;
import irvine.oeis.triangle.ProductRatioTriangle;

/**
 * A099927 Pellonomial triangle P(k,n) read by rows.
 * @author Gregory Morse
 */
public class A099927 extends ProductRatioTriangle {

  /** Construct the sequence. */
  public A099927() {
    super(MemorySequence.cache(0, new PartialProductSequence(new A000129().skip()), 1));
  }
}
