package irvine.oeis.a296;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a102.A102659;

/**
 * A296657 Triangle whose n-th row is the concatenated sequence of all binary Lyndon words of length n in lexicographic order.
 * @author Gregory Morse
 */
public class A296657 extends Sequence1 {

  private final A102659 mWords = new A102659();
  private String mWord = "";
  private int mPosition = 0;

  @Override
  public Z next() {
    if (mPosition == mWord.length()) {
      mWord = mWords.next().toString();
      mPosition = 0;
    }
    return Z.valueOf(mWord.charAt(mPosition++) - '1');
  }
}
