package irvine.oeis.a356;

import irvine.math.PrimorialCoprimeRounding;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A356318 Numbers k such that the least j &gt;= k for which k and A276086(j) are coprime is a nontrivial multiple of k, where A276086 is the primorial base exp-function.
 * @author Gregory Morse
 */
public class A356318 extends FilterSequence {

  /** Construct the sequence. */
  public A356318() {
    super(1, new A000027(), n -> {
      final Z j = PrimorialCoprimeRounding.round(n, true);
      return j.compareTo(n) > 0 && j.mod(n).isZero();
    });
  }
}
