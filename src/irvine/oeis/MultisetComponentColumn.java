package irvine.oeis;

/**
 * Multisets of a fixed number of nonempty components by total size.
 * @author Gregory Morse
 */
public class MultisetComponentColumn extends LambdaSequence {

  /**
   * Construct the sequence.
   * @param k number of components and first index
   * @param table multisets by size and number of components
   */
  protected MultisetComponentColumn(final int k, final MultisetComponents table) {
    super(k, n -> table.count(Math.toIntExact(n), k));
  }
}
