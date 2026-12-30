package irvine.oeis.a270;

import irvine.math.z.Z;
import irvine.oeis.Combiner;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a055.A055773;
import irvine.oeis.a130.A130087;

/**
 * A270975 Indices i such that A055773(i) is not equal to A130087(i).
 * @author Gregory Morse
 */
public class A270975 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A270975() {
    super(1, 1, new Combiner(new A055773().skip(1), new A130087(), Z::subtract), k -> !k.isZero());
  }
}
