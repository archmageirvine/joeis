package irvine.oeis.a060;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A060345 An expansion related to Yukawa coupling.
 * @author Sean A. Irvine
 */
public class A060345 extends Sequence0 {

  private final A060041 mSeq = new A060041();
  private final List<Z> mTerms = new ArrayList<>();

  @Override
  public Z next() {
    final int n = mTerms.size();
    final Z t = mSeq.next();
    mTerms.add(t.multiply(n).multiply(n).multiply(n));
    return n == 0 ? t : Integers.SINGLETON.sumdiv(n, d -> mTerms.get(Math.toIntExact(d)));
  }
}
