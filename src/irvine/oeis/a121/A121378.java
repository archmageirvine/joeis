package irvine.oeis.a121;

import java.nio.charset.Charset;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A121378 EBCDIC codes for decimal digits.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A121378 extends FiniteSequence {

  /** Construct the sequence. */
  public A121378() {
    super(1, FINITE, new Z[0]);
    for (final byte b : "0123456789".getBytes(Charset.forName("IBM037"))) {
      add(Z.valueOf(Byte.toUnsignedInt(b)));
    }
  }
}
