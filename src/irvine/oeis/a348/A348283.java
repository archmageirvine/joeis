package irvine.oeis.a348;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001477;

/**
 * A348283 Numbers that are multiples of their arithmetic derivative, A003415.
 * @author Gregory Morse
 */
public class A348283 extends FilterSequence {

  /** Construct the sequence. */
  public A348283() {
    super(1, new A001477(), n -> {
      final Z d = Functions.ARD.z(n);
      return d.isZero() ? n.isZero() : n.mod(d).isZero();
    });
  }
}
