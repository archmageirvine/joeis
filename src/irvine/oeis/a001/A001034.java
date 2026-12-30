package irvine.oeis.a001;

import irvine.oeis.DistinctSequence;
import irvine.oeis.a109.A109379;

/**
 * A001034 Orders of noncyclic simple groups (without repetition).
 * @author Gregory Morse
 */
public class A001034 extends DistinctSequence {

  /** Construct the sequence. */
  public A001034() {
    super(1, new A109379());
  }
}
