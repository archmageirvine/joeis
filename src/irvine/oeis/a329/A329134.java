package irvine.oeis.a329;

import irvine.oeis.CompositionParts;
import irvine.oeis.HeinzPartitionSequence;

/**
 * A329134 Numbers whose differences of prime indices are a periodic word.
 * @author Gregory Morse
 */
public class A329134 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A329134() {
    super(false, p -> CompositionParts.period(differences(p, false)) < p.length - 1);
  }
}
