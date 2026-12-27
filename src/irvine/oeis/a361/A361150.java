package irvine.oeis.a361;

import irvine.math.z.Z;
import irvine.oeis.Combiner;
import irvine.oeis.FilterIndexSequence;
import irvine.oeis.PrependSequence;
import irvine.oeis.a014.A014284;

/**
 * A361150 a(n) = A014284(n^2) + A014284(n^2-1).
 * @author Gregory Morse
 */
public class A361150 extends FilterIndexSequence {

  /** Construct the sequence. */
  public A361150() {
    super(1, new Combiner(new A014284(), new PrependSequence(1, new A014284(), 0L), Combiner.ADD), 1, n -> Z.valueOf(n).square());
  }
}
