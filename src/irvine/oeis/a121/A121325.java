package irvine.oeis.a121;

import java.util.Arrays;
import java.util.Collections;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.triangle.DivisorRows;

/**
 * A121325 Irregular triangle read by rows in which the n-th row gives the prime factors of 4*n^2 + 1 with repetition.
 * @author Gregory Morse
 */
public class A121325 extends DivisorRows {

  /** Construct the sequence. */
  public A121325() {
    super(1, 1, n -> {
      final FactorSequence fs = Jaguar.factor(Z.valueOf(n).square().multiply(4).add(1));
      return Arrays.stream(fs.toZArray()).sorted().flatMap(p -> Collections.nCopies(fs.getExponent(p), p).stream()).toArray(Z[]::new);
    });
  }
}
