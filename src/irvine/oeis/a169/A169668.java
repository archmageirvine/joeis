package irvine.oeis.a169;

import irvine.oeis.a168.A168467;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A169668 The product of factorials s! where s belongs to the multiset of exponents of the Lie groups G=Br or G=Cr. Also 2^r times the classical Lie superfactorial of type Br ~ SO(2r+1). Also 2^{r(r-1)} times the Lie superfactorial of type Cr ~ Sp(2r). Duplicate of A168467.
 * @author Gregory Morse
 */
public class A169668 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A169668() {
    super(2, new A168467().skip(), k -> k);
  }
}
