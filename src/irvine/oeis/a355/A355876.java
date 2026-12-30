package irvine.oeis.a355;

import java.util.HashMap;

import irvine.math.group.RealQuadraticClassNumber;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a000.A000040;

/**
 * A355876 Smallest prime p == 1 (mod 8) such that Q(sqrt(p)) has class number 2n+1.
 * @author Gregory Morse
 */
public class A355876 extends Sequence0 {

  private final A000040 mPrimes = new A000040();
  private final HashMap<Integer, Z> mFirst = new HashMap<>();
  private final int mResidue;
  private int mH = -1;

  /**
   * Construct the sequence.
   * @param residue residue class modulo 8
   */
  protected A355876(final int residue) {
    mResidue = residue;
  }

  /** Construct the sequence. */
  public A355876() {
    this(1);
  }

  @Override
  public Z next() {
    mH += 2;
    // Spread jumps in the least prime over successive calls. Always
    // continue until the requested class number has actually occurred.
    int ahead = Math.min(1024, mH * mH);
    while (ahead > 0 || !mFirst.containsKey(mH)) {
      final Z p = mPrimes.next();
      if (p.mod(8) == mResidue) {
        --ahead;
        mFirst.putIfAbsent(RealQuadraticClassNumber.count(p.intValueExact(), false), p);
      }
    }
    return mFirst.get(mH);
  }
}
