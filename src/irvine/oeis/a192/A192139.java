package irvine.oeis.a192;

import irvine.math.z.Z;
import irvine.oeis.PrependSequence;
import irvine.oeis.PrimePowerMergeSequence;
import irvine.oeis.a001.A001477;
import irvine.oeis.a002.A002385;

/**
 * A192139 Powers p^m, m &gt;= 0, of palindromic primes p (A002385).
 * @author Gregory Morse
 */
public class A192139 extends PrependSequence {

  /** Construct the sequence. */
  public A192139() {
    super(1, new PrimePowerMergeSequence(new A002385(), new A001477().skip(1)), Z.ONE);
  }
}
