package irvine.oeis.a358;

import irvine.math.z.Z;
import irvine.oeis.CompositionPartSequence;
import irvine.oeis.CompositionParts;

/**
 * A358333 By concatenating the standard compositions for each part of the n-th standard composition, we get a sequence of length a(n). Row-lengths of A357135.
 * @author Gregory Morse
 */
public class A358333 extends CompositionPartSequence {

  /** Construct the sequence. */
  public A358333() {
    super(0, 0, p -> Z.valueOf(CompositionParts.expandParts(p).length));
  }
}
