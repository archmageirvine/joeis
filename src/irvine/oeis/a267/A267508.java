package irvine.oeis.a267;

import java.util.Arrays;

import irvine.oeis.CompositionParts;
import irvine.oeis.CompositionRankTransform;
import irvine.oeis.Sequence;
import irvine.oeis.a000.A000027;

/**
 * A267508 Smallest number "c-equivalent" to n.
 * @author Gregory Morse
 */
public class A267508 extends CompositionRankTransform {

  protected A267508(final int offset, final Sequence seq) {
    super(offset, seq, parts -> {
      Arrays.sort(parts);
      return CompositionParts.rank(CompositionParts.reverse(parts));
    });
  }

  /** Construct the sequence. */
  public A267508() {
    this(1, new A000027());
  }
}
