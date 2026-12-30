package irvine.oeis.a322;

import java.util.function.UnaryOperator;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a289.A289271;
import irvine.oeis.a289.A289272;

/**
 * A322990 a(n) = A289272(floor(A289271(n)/2)).
 * @author Gregory Morse
 */
public class A322990 extends Sequence1 {

  private final A289271 mEncoder = new A289271();
  private final A289272 mDecoder = new A289272();
  private final UnaryOperator<Z> mTransform;

  protected A322990(final UnaryOperator<Z> transform) {
    mTransform = transform;
  }

  /** Construct the sequence. */
  public A322990() {
    this(Z::divide2);
  }

  @Override
  public Z next() {
    return mDecoder.decode(mTransform.apply(mEncoder.next()));
  }
}
