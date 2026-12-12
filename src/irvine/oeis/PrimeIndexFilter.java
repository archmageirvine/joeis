package irvine.oeis;

import java.util.function.Predicate;

import irvine.math.partition.PrimeIndexPartition;
import irvine.oeis.a000.A000027;

/**
 * Selects Heinz numbers by a predicate on the corresponding partition.
 * @author Gregory Morse
 */
public class PrimeIndexFilter extends FilterSequence {

  /**
   * Construct the sequence.
   * @param offset sequence offset
   * @param predicate partition predicate
   */
  public PrimeIndexFilter(final int offset, final Predicate<PrimeIndexPartition> predicate) {
    super(offset, new A000027(), n -> predicate.test(new PrimeIndexPartition(n)));
  }
}
