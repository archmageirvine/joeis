package irvine.oeis.a371;

import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001477;
import irvine.oeis.base.BinaryIndexTransforms;

/**
 * A371292 Numbers whose binary indices have prime indices covering an initial interval of positive integers.
 * @author Gregory Morse
 */
public class A371292 extends FilterSequence {

  /** Construct the sequence. */
  public A371292() {
    super(0, new A001477(), BinaryIndexTransforms::primePrefix);
  }
}
