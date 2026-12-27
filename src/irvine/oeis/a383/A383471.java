package irvine.oeis.a383;

import irvine.math.cr.CR;
import irvine.oeis.LambdaSequence;

/**
 * A383471 a(n) = round(Product_{k=1..n} (1 + 1/2^2^(-k))).
 * @author Gregory Morse
 */
public class A383471 extends LambdaSequence {

  protected A383471(final boolean reciprocal) {
    super(0, n -> {
      // The product telescopes by successive differences of squares.
      final CR t = CR.TWO.log().shiftRight(Math.toIntExact(n)).exp().subtract(CR.ONE).inverse();
      return (reciprocal ? t.add(CR.ONE).divide(2) : t).round();
    });
  }

  /** Construct the sequence. */
  public A383471() {
    this(true);
  }
}
