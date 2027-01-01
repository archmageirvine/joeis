package irvine.oeis.a096;

import irvine.math.cr.CR;
import irvine.math.z.Z;
import irvine.oeis.cons.RapidRealSum;

/**
 * A096251 Decimal expansion of Sum(1/n^(n/2)).
 * @author Gregory Morse
 */
public class A096251 extends RapidRealSum {

  /** Construct the sequence. */
  public A096251() {
    super(1, 1, true,
      k -> CR.valueOf(Z.valueOf(k).pow(k)).sqrt().inverse());
  }
}
