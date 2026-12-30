package irvine.oeis.a091;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a242.A242095;

/**
 * A091059 Number of n X n matrices over symbol set {1,2} equivalent under any permutation of row, columns or the symbol set.
 * @author Gregory Morse
 */
public class A091059 extends Sequence0 {

  private final int mSymbols;
  private int mN = -1;

  /**
   * Construct the sequence for a given alphabet size.
   * @param symbols number of symbols
   */
  protected A091059(final int symbols) {
    mSymbols = symbols;
  }

  /** Construct the sequence. */
  public A091059() {
    this(2);
  }

  @Override
  public Z next() {
    ++mN;
    return A242095.count(mN, mN, mSymbols);
  }
}
