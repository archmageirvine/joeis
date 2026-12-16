package irvine.oeis.a338;

import irvine.oeis.DistinctPartCompositions;
import irvine.oeis.a002.A002113;

/**
 * A338847 Number of compositions (ordered partitions) of n into distinct decimal palindromes.
 * @author Gregory Morse
 */
public class A338847 extends DistinctPartCompositions {

  /** Construct the sequence. */
  public A338847() {
    super(new A002113().skip());
  }
}
