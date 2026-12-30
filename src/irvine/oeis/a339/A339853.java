package irvine.oeis.a339;

import java.util.ArrayDeque;
import java.util.Queue;

import irvine.math.z.Z;
import irvine.oeis.recur.LeastUnusedMultipleSequence;

/**
 * A339853 Read one digit d at the time, starting from the first one; extend S with the smallest multiple of d not yet present in the sequence. Zeros are not read.
 * @author Gregory Morse
 */
public class A339853 extends LeastUnusedMultipleSequence {

  private final Queue<Integer> mDigits = new ArrayDeque<>();

  /** Construct the sequence. */
  public A339853() {
    super(1);
  }

  @Override
  protected Z select(final Z h, final Z i, final Z j) {
    for (final char c : j.toString().toCharArray()) {
      if (c != '0') {
        mDigits.add(c - '0');
      }
    }
    return multiple(Z.valueOf(mDigits.remove()));
  }
}
