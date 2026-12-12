package irvine.oeis.a155;

import irvine.oeis.ExactPrimePredicate;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A155760
 * @author Gregory Morse
 */
public class A155760 extends FilterSequence {

  /** Construct the sequence. */
  public A155760() {
    super(1, new A000027(), k -> ExactPrimePredicate.is(k)
      && ExactPrimePredicate.is(k.add(30))
      && ExactPrimePredicate.is(k.add(60)));
  }
}
