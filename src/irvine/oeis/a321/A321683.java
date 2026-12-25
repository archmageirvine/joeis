package irvine.oeis.a321;

import java.util.HashSet;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001477;
import irvine.oeis.transform.PrimorialDigits;

/**
 * A321683 Numbers with distinct digits in primorial base.
 * @author Gregory Morse
 */
public class A321683 extends FilterSequence {

  /** Construct the sequence. */
  public A321683() {
    super(1, new A001477(), n -> {
      final List<Z> d = PrimorialDigits.digits(n);
      return new HashSet<>(d).size() == d.size();
    });
  }
}
