package irvine.oeis.a256;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001477;

/**
 * A256706 Numbers whose arithmetic derivative A003415 is a square different from 1.
 * @author Gregory Morse
 */
public class A256706 extends FilterSequence {

  /** Construct the sequence. */
  public A256706() {
    super(1, new A001477(), n -> {
      final Z d = Functions.ARD.z(n);
      return !d.isOne() && d.isSquare();
    });
  }
}
