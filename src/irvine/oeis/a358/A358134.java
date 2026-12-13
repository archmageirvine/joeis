package irvine.oeis.a358;

import irvine.oeis.CompositionPartArray;
import irvine.oeis.CompositionParts;

/**
 * A358134 Triangle read by rows whose n-th row lists the partial sums of the n-th composition in standard order (row n of A066099).
 * @author Gregory Morse
 */
public class A358134 extends CompositionPartArray {

  /** Construct the sequence. */
  public A358134() {
    super(1, p -> CompositionParts.prefixSums(p));
  }
}
