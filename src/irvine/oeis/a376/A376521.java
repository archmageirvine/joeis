package irvine.oeis.a376;

import java.util.HashSet;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a037.A037201;

/**
 * A376521 Sorted positions of first appearances in the run-compression (A037201) of the first differences (A001223) of the prime numbers (A000040).
 * @author Gregory Morse
 */
public class A376521 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A376521() {
    super(1, 1, new A037201(), new HashSet<Z>()::add);
  }
}
